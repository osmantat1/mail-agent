'use client';

import { useState, useEffect } from 'react';
import { Button } from '@/components/ui/button';
import { Card, CardContent, CardFooter, CardHeader, CardTitle } from '@/components/ui/card';
import { Input } from '@/components/ui/input';
import { Textarea } from '@/components/ui/textarea';
import { Draft } from '@/lib/api';
import { Loader2, Check, X } from 'lucide-react';

interface DraftEditorProps {
  draft: Draft;
  onApprove: (id: number) => Promise<void>;
  onReject: (id: number) => Promise<void>;
  onSave: (id: number, content: string) => Promise<void>;
}

export function DraftEditor({ draft, onApprove, onReject, onSave }: DraftEditorProps) {
  const [draftBody, setDraftBody] = useState(draft.finalText || draft.draftText || '');
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    setDraftBody(draft.finalText || draft.draftText || '');
  }, [draft]);

  const handleSave = async () => {
    setLoading(true);
    try {
      await onSave(draft.id, draftBody);
    } finally {
      setLoading(false);
    }
  };

  const handleApprove = async () => {
    setLoading(true);
    try {
      await onApprove(draft.id);
    } finally {
      setLoading(false);
    }
  };

  return (
    <Card className="w-full">
      <CardHeader>
        <CardTitle>Draft Response</CardTitle>
      </CardHeader>
      <CardContent className="space-y-4">
        <div className="grid gap-2">
          <label className="text-sm font-medium">To:</label>
          <Input value={draft.email.sender} readOnly disabled />
        </div>
        <div className="grid gap-2">
          <label className="text-sm font-medium">Subject:</label>
          <Input value={`Re: ${draft.email.subject}`} readOnly />
        </div>
        <div className="grid gap-2">
          <label className="text-sm font-medium">Message:</label>
          <Textarea
            value={draftBody}
            onChange={(e) => setDraftBody(e.target.value)}
            className="min-h-[300px]"
          />
        </div>
      </CardContent>
      <CardFooter className="flex justify-between">
        <Button variant="destructive" onClick={() => onReject(draft.id)} disabled={loading}>
          <X className="mr-2 h-4 w-4" /> Reject
        </Button>
        <div className="flex gap-2">
          <Button variant="outline" onClick={handleSave} disabled={loading}>
            Save Draft
          </Button>
          <Button onClick={handleApprove} disabled={loading}>
            {loading ? <Loader2 className="mr-2 h-4 w-4 animate-spin" /> : <Check className="mr-2 h-4 w-4" />}
            Approve & Send
          </Button>
        </div>
      </CardFooter>
    </Card>
  );
}
