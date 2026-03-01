'use client';

import { Suspense, useEffect, useState } from 'react';
import { useSearchParams, useRouter } from 'next/navigation';
import { getPendingDrafts, getDraft, updateDraft, approveDraft, rejectDraft, Draft } from '@/lib/api';
import { DraftEditor } from '@/components/DraftEditor';
import { Button } from '@/components/ui/button';
import { ArrowLeft, Edit2 } from 'lucide-react';
import { Table, TableBody, TableCell, TableHead, TableHeader, TableRow } from '@/components/ui/table';
import { Badge } from '@/components/ui/badge';
import Link from 'next/link';

function DraftsContent() {
  const searchParams = useSearchParams();
  const router = useRouter();
  const id = searchParams.get('id');
  // drafts list 
  const [drafts, setDrafts] = useState<Draft[]>([]);
  const [selectedDraft, setSelectedDraft] = useState<Draft | null>(null);
  const [loading, setLoading] = useState(true);

  // Fetch list or single email based on view
  useEffect(() => {
    if (id) {
       setLoading(true);
       getDraft(Number(id)).then(draft => {
         setSelectedDraft(draft);
         setLoading(false);
       }).catch(err => {
         console.error(err);
         setLoading(false);
       });
    } else {
       setLoading(true);
       getPendingDrafts().then(data => {
         setDrafts(data);
         setLoading(false);
       }).catch(err => {
         console.error(err);
         setLoading(false);
       });
    }
  }, [id]);

  const handleSave = async (id: number, content: string) => {
    await updateDraft(id, content);
    // Refresh?
  };

  const handleApprove = async (id: number) => {
    await approveDraft(id);
    router.push('/drafts');
  };

  const handleReject = async (id: number) => {
    await rejectDraft(id);
    router.push('/drafts');
  };

  if (id && selectedDraft) {
    return (
      <div className="max-w-4xl mx-auto space-y-4">
        <Button variant="ghost" onClick={() => router.push('/drafts')}>
          <ArrowLeft className="mr-2 h-4 w-4" /> Back to Drafts
        </Button>
        <DraftEditor 
          draft={selectedDraft} 
          onSave={handleSave} 
          onApprove={handleApprove} 
          onReject={handleReject} 
        />
      </div>
    );
  }

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <h1 className="text-3xl font-bold tracking-tight">Drafts</h1>
      </div>
      
      {loading ? (
        <div className="space-y-2">
            <div className="h-12 bg-muted rounded animate-pulse" />
            <div className="h-12 bg-muted rounded animate-pulse" />
            <div className="h-12 bg-muted rounded animate-pulse" />
        </div>
      ) : (
         <div className="rounded-md border">
          <Table>
            <TableHeader>
              <TableRow>
                <TableHead>Sender</TableHead>
                <TableHead>Original Subject</TableHead>
                <TableHead className="w-[150px]">Created At</TableHead>
                <TableHead className="text-right">Action</TableHead>
              </TableRow>
            </TableHeader>
            <TableBody>
              {drafts.length === 0 ? (
                <TableRow>
                  <TableCell colSpan={4} className="text-center py-10 text-muted-foreground">
                    No pending drafts.
                  </TableCell>
                </TableRow>
              ) : drafts.map((draft) => (
                <TableRow key={draft.id}>
                  <TableCell className="font-medium">{draft.email.sender}</TableCell>
                  <TableCell>{draft.email.subject}</TableCell>
                  <TableCell suppressHydrationWarning>
                    {draft.createdAt ? new Date(draft.createdAt).toLocaleDateString() : '-'}
                  </TableCell>
                  <TableCell className="text-right">
                    <Button variant="ghost" size="icon" asChild>
                      <Link href={`/drafts?id=${draft.id}`}>
                        <Edit2 className="h-4 w-4" />
                        <span className="sr-only">Edit Draft</span>
                      </Link>
                    </Button>
                  </TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </div>
      )}
    </div>
  );
}

export default function DraftsPage() {
  return (
    <Suspense fallback={<div>Loading...</div>}>
      <DraftsContent />
    </Suspense>
  );
}
