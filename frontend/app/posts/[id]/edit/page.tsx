"use client";

import { useState, useEffect } from 'react';
import { useParams } from 'next/navigation';

// 임시 게시물 데이터 타입 정의
interface Post {
  title: string;
  content: string;
}

export default function EditPostPage() {
  const params = useParams();
  const { id } = params;
  const [post, setPost] = useState<Post | null>(null);
  const [title, setTitle] = useState('');
  const [content, setContent] = useState('');

  useEffect(() => {
    if (!id) return;
    // 임시 목업 데이터
    const fetchPost = () => {
      // 실제로는 API를 호출하여 id에 해당하는 게시물 데이터를 가져옵니다.
      const mockPost: Post = {
        title: `게시물 ${id} 제목`,
        content: `게시물 ${id}의 내용입니다.`,
      };
      setPost(mockPost);
      setTitle(mockPost.title);
      setContent(mockPost.content);
    };

    fetchPost();
  }, [id]);

  if (!post) {
    return <div>로딩 중...</div>;
  }

  const handleSubmit = (event: React.FormEvent) => {
    event.preventDefault();
    console.log('수정된 데이터:', { title, content });
    // TODO: 백엔드 API가 구현되면 실제 PUT/PATCH 요청을 보내도록 수정해야 합니다.
  };

  return (
    <div className="container mx-auto p-4">
      <h1 className="text-2xl font-bold mb-4">게시물 수정</h1>
      <p className="mb-4">게시물 ID: {id}</p>
      <form onSubmit={handleSubmit} className="space-y-4">
        <div>
          <label htmlFor="title" className="block text-sm font-medium text-gray-700">제목</label>
          <input
            id="title"
            type="text"
            value={title}
            onChange={(e) => setTitle(e.target.value)}
            className="mt-1 block w-full px-3 py-2 bg-white border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm"
          />
        </div>
        <div>
          <label htmlFor="content" className="block text-sm font-medium text-gray-700">내용</label>
          <textarea
            id="content"
            value={content}
            onChange={(e) => setContent(e.target.value)}
            className="mt-1 block w-full px-3 py-2 bg-white border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm"
          />
        </div>
        <button type="submit" className="inline-flex justify-center py-2 px-4 border border-transparent shadow-sm text-sm font-medium rounded-md text-white bg-indigo-600 hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500">
          저장
        </button>
      </form>
    </div>
  );
}
