/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.YGZWpublic.banjie;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.ygzwutil.bs.YgBS;
/*    */ import com.insigma.siis.local.business.ygzwutil.bs.YgDTO;
/*    */ import com.insigma.siis.local.module.accoutmgmt.YGZWpublic.banjie.BanJieForm;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ public class BanJieVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void Save(BanJieForm form) throws Exception {
/* 16 */     if (!"F0801".equals(form.getAaa121()) && 
/* 17 */       "".equals(form.getAac001().toString())) {
/* 18 */       throw new AppException("闈炵即璐规牳瀹氫笟鍔¤鍏堥€夋嫨浜哄憳!");
/*    */     }
/*    */ 
/*    */     
/* 22 */     HBSession session = HBUtil.getHBSession();
/* 23 */     String ayg002 = "";
/* 24 */     String strx = "select ayg002,ayg004,functionid from yg02 where functionid='" + form.getAaa121() + "'";
/* 25 */     SQLQuery sQLQuery1 = session.createSQLQuery(strx);
/* 26 */     if (sQLQuery1.list().size() > 0) {
/*    */       
/* 28 */       Object[] yg02obj = sQLQuery1.list().get(0);
/* 29 */       ayg002 = yg02obj[0].toString();
/*    */     } 
/* 31 */     String functionid = "";
/* 32 */     String strx1 = "select ayg002,ayg004,functionid from yg02 where ayg004='03' and  ayg002='" + ayg002 + "'";
/* 33 */     SQLQuery sQLQuery2 = session.createSQLQuery(strx1);
/* 34 */     if (sQLQuery2.list().size() > 0) {
/*    */       
/* 36 */       Object[] yg02obj = sQLQuery2.list().get(0);
/* 37 */       functionid = yg02obj[2].toString();
/*    */     } 
/*    */ 
/*    */ 
/*    */     
/* 42 */     String sql = "select aac001,ayg006 from Yg03 a where 1=1 and ayg004='03' and a.ayg006='鎵ц鎴愬姛' and ayg002='" + ayg002 + "'";
/* 43 */     if (!"".equals(form.getAaa121())) {
/* 44 */       sql = String.valueOf(sql) + " and functionid='" + functionid + "'";
/*    */     }
/* 46 */     if (!"".equals(form.getAac001())) {
/* 47 */       sql = String.valueOf(sql) + " and aac001='" + form.getAac001() + "' and not exists (select 1 from Yg03 where  aac001=a.aac001 and ayg006='鎵ц鎴愬姛' and unid>a.unid ) ";
/*    */     }
/* 49 */     SQLQuery sQLQuery3 = session.createSQLQuery(sql);
/* 50 */     if (sQLQuery3.list().size() == 0) {
/* 51 */       throw new AppException("鏈壘鍒伴渶瑕佸姙缁撶殑涓氬姟鏁版嵁!");
/*    */     }
/* 53 */     for (int i = 0; i < sQLQuery3.list().size(); i++) {
/* 54 */       Object[] obj = sQLQuery3.list().get(i);
/*    */       
/* 56 */       YgDTO dto = new YgDTO();
/* 57 */       dto.setAaa121(form.getAaa121());
/* 58 */       dto.setAac001(obj[0].toString());
/* 59 */       dto.setFunctionid(form.getAaa121());
/* 60 */       dto.setSyncStatus("I");
/* 61 */       dto.setSystemid("005");
/* 62 */       dto.setFromdata("0");
/* 63 */       dto.setEae024("0");
/* 64 */       YgBS bs = new YgBS();
/* 65 */       bs.banjie(dto);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\YGZWpublic\banjie\BanJieVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
