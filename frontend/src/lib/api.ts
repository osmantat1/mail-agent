import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

export interface Email {
  id: number;
  gmailId: string;
  sender: string;
  subject: string;
  body: string;
  receivedAt: string;
  status: 'BEKLIYOR' | 'ATLANDI' | 'GONDERILDI' | 'REDDEDILDI' | 'HATA';
}

export interface Draft {
  id: number;
  email: Email;
  draftText: string;
  editedText?: string;
  finalText: string;
  createdAt: string;
}

export const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

export const getEmails = async () => {
  const response = await api.get<Email[]>('/emails');
  return response.data;
};

export const getEmail = async (id: number) => {
  const response = await api.get<Email>(`/emails/${id}`);
  return response.data;
};

export const getPendingDrafts = async () => {
  const response = await api.get<Draft[]>('/drafts');
  return response.data;
};

export const getDraft = async (id: number) => {
  const response = await api.get<Draft>(`/drafts/${id}`);
  return response.data;
};

export const updateDraft = async (id: number, editedText: string) => {
  return api.put(`/drafts/${id}`, { editedText });
};

export const approveDraft = async (id: number) => {
  return api.post(`/drafts/${id}/approve`);
};

export const rejectDraft = async (id: number) => {
  return api.post(`/drafts/${id}/reject`);
};
