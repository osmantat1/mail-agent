'use client';

import Link from 'next/link';
import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableHeader,
  TableRow,
} from '@/components/ui/table';
import { Badge } from '@/components/ui/badge';
import { Button } from '@/components/ui/button';
import { Email } from '@/lib/api';
import { Edit2, Eye } from 'lucide-react';

interface EmailTableProps {
  emails: Email[];
  showActions?: boolean;
}

const statusColors: Record<string, string> = {
  BEKLIYOR: 'bg-yellow-500',
  ATLANDI: 'bg-gray-500',
  GONDERILDI: 'bg-green-500',
  REDDEDILDI: 'bg-red-500',
  HATA: 'bg-red-700',
};

export function EmailTable({ emails, showActions = true }: EmailTableProps) {
  if (!emails || emails.length === 0) {
    return <div className="text-center py-10 text-muted-foreground">No emails found.</div>;
  }

  return (
    <div className="rounded-md border">
      <Table>
        <TableHeader>
          <TableRow>
            <TableHead className="w-[100px]">Status</TableHead>
            <TableHead>Sender</TableHead>
            <TableHead>Subject</TableHead>
            <TableHead className="w-[150px]">Date</TableHead>
            {showActions && <TableHead className="text-right">Actions</TableHead>}
          </TableRow>
        </TableHeader>
        <TableBody>
          {emails.map((email) => (
            <TableRow key={email.id}>
              <TableCell>
                <Badge className={statusColors[email.status] || 'bg-gray-500'}>
                  {email.status}
                </Badge>
              </TableCell>
              <TableCell className="font-medium">{email.sender}</TableCell>
              <TableCell>{email.subject}</TableCell>
              <TableCell suppressHydrationWarning>
                {email.receivedAt ? new Date(email.receivedAt).toLocaleDateString() : '-'}
              </TableCell>
              {showActions && (
                <TableCell className="text-right">
                  {email.status === 'BEKLIYOR' ? (
                    <Button variant="ghost" size="icon" asChild>
                      <Link href={`/drafts?id=${email.id}`}>
                        <Edit2 className="h-4 w-4" />
                        <span className="sr-only">Review Draft</span>
                      </Link>
                    </Button>
                  ) : (
                    <Button variant="ghost" size="icon" asChild>
                      <Link href={`/history/${email.id}`}>
                        <Eye className="h-4 w-4" />
                        <span className="sr-only">View</span>
                      </Link>
                    </Button>
                  )}
                </TableCell>
              )}
            </TableRow>
          ))}
        </TableBody>
      </Table>
    </div>
  );
}
