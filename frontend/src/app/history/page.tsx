'use client';

import { useEffect, useState } from 'react';
import { getEmails, Email } from '@/lib/api';
import { EmailTable } from '@/components/EmailTable';

export default function HistoryPage() {
  const [emails, setEmails] = useState<Email[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    getEmails().then((data) => {
      // Filter non-pending
      setEmails(data.filter(e => e.status !== 'BEKLIYOR'));
      setLoading(false);
    }).catch(err => {
      console.error(err);
      setLoading(false);
    });
  }, []);

  return (
    <div className="space-y-6">
      <div className="flex items-center justify-between">
        <h1 className="text-3xl font-bold tracking-tight">History</h1>
      </div>
      {loading ? (
        <div className="space-y-2">
            <div className="h-12 bg-muted rounded animate-pulse" />
            <div className="h-12 bg-muted rounded animate-pulse" />
            <div className="h-12 bg-muted rounded animate-pulse" />
        </div>
      ) : (
        <EmailTable emails={emails} showActions={false} />
      )}
    </div>
  );
}
