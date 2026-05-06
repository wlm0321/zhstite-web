/*    */ package WEB.com.insigma.siis.local.common;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sysmanager.comm.entity.SysUserArea;
/*    */ import com.insigma.siis.local.business.common.entity.Aa10;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.HashMap;
/*    */ import java.util.HashSet;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.Set;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class UserAreaRef
/*    */ {
/*    */   public List<SysUserArea> getUserAreaList(String userid) throws AppException {
/* 22 */     HBSession session = HBUtil.getHBSession();
/* 23 */     Query query = session.createQuery("select a from SysUserArea a,SysUser b where a.userid = b.userid and  b.username = :userid");
/* 24 */     query.setString("userid", userid);
/* 25 */     List<SysUserArea> list = query.list();
/* 26 */     return list;
/*    */   }
/*    */   
/*    */   public Map<String, Set<String>> getAreaList(String userid) throws AppException {
/* 30 */     List<SysUserArea> list = getUserAreaList(userid);
/* 31 */     Map<String, Set<String>> map = new HashMap<String, Set<String>>();
/* 32 */     for (int i = 0; i < list.size(); i++) {
/* 33 */       SysUserArea area = list.get(i);
/* 34 */       if (map.containsKey(area.getAaa100())) {
/* 35 */         Set<String> set = map.get(area.getAaa100());
/* 36 */         if (!set.contains(area.getAreaid()))
/* 37 */           set.add(area.getAreaid()); 
/*    */       } else {
/* 39 */         Set<String> set = new HashSet<String>();
/* 40 */         set.add(area.getAreaid());
/* 41 */         map.put(area.getAaa100(), set);
/*    */       } 
/*    */     } 
/* 44 */     return map;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getUserDescription() throws AppException {
/* 49 */     String username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 50 */     HBSession session = HBUtil.getHBSession();
/* 51 */     Query query = session.createQuery("select b from SysUser a,Aa10 b where a.description=b.aaa103 and b.aaa100='EAB009' and b.aae100='1' and a.username = :username");
/* 52 */     query.setString("username", username);
/* 53 */     List<Aa10> list = query.list();
/* 54 */     Aa10 aa10 = new Aa10();
/* 55 */     if (list.size() > 0) {
/* 56 */       aa10 = list.get(0);
/*    */     }
/* 58 */     return aa10.getAaa102();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\common\UserAreaRef.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
