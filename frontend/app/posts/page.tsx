
type Post = {
  id: number;
  title: string;
  content: string;
};

async function getPosts(): Promise<Post[]> {
  // 백엔드 API가 준비되면 아래 주석을 해제하고 실제 API 주소로 변경합니다.
  // const response = await fetch('http://localhost:8080/posts', { cache: 'no-store' });
  // if (!response.ok) {
  //   throw new Error('Failed to fetch posts');
  // }
  // return response.json();

  // 임시 목업 데이터
  const mockPosts: Post[] = [
    { id: 1, title: '첫 번째 게시물', content: '첫 번째 게시물 내용입니다. 이 내용은 카드 형태로 표시됩니다.' },
    { id: 2, title: '두 번째 게시물', content: '두 번째 게시물 내용입니다. 이 내용은 카드 형태로 표시됩니다.' },
    { id: 3, title: '세 번째 게시물', content: '세 번째 게시물 내용입니다. 이 내용은 카드 형태로 표시됩니다.' },
  ];

  // API 호출을 시뮬레이션하기 위해 약간의 지연을 줍니다.
  return new Promise((resolve) => setTimeout(() => resolve(mockPosts), 500));
}

const PostsPage = async () => {
  const posts = await getPosts();

  return (
    <div className="min-h-screen bg-gray-100 p-8">
      <div className="container mx-auto">
        <h1 className="text-4xl font-extrabold mb-8 text-center text-gray-800">게시물 목록</h1>
        <div className="grid gap-8 md:grid-cols-2 lg:grid-cols-3">
          {posts.map((post) => (
            <div key={post.id} className="bg-white rounded-lg shadow-md p-6 transform hover:scale-105 transition-transform duration-300">
              <h2 className="text-2xl font-bold mb-2 text-gray-900">{post.title}</h2>
              <p className="text-gray-700">{post.content}</p>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
};

export default PostsPage;
