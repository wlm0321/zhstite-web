/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.MedOrgMgmtDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MedOrgAccountsMgmtBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<Kb01> query(MedOrgMgmtDTO momdto) {
/* 35 */     StringBuffer sql = new StringBuffer();
/* 36 */     sql.append("from Kb01 a where 1=1");
/* 37 */     if (momdto.getAkb020() != null && !momdto.getAkb020().equals("")) {
/* 38 */       sql.append(" and a.akb020 like '%" + momdto.getAkb020() + "%'");
/*    */     }
/* 40 */     if (momdto.getAae044() != null && !momdto.getAae044().equals("")) {
/* 41 */       sql.append(" and a.aae044 like '%" + momdto.getAae044() + "%'");
/*    */     }
/* 43 */     if (momdto.getAka101() != null && !momdto.getAka101().equals("")) {
/* 44 */       sql.append(" and a.aka101 = '" + momdto.getAka101() + "'");
/*    */     }
/* 46 */     if (momdto.getAkb023() != null && !momdto.getAkb023().equals("")) {
/* 47 */       sql.append(" and a.akb023 = '" + momdto.getAkb023() + "'");
/*    */     }
/* 49 */     if (momdto.getAkb022() != null && !momdto.getAkb022().equals("")) {
/* 50 */       sql.append(" and a.akb022 = '" + momdto.getAkb022() + "'");
/*    */     }
/* 52 */     if (momdto.getAka020() != null && !momdto.getAka020().equals("")) {
/* 53 */       sql.append(" and a.aka020 like '%" + momdto.getAka020().toUpperCase() + "%'");
/*    */     }
/* 55 */     if (momdto.getAka021() != null && !momdto.getAka021().equals("")) {
/* 56 */       sql.append(" and a.aka021 like '%" + momdto.getAka021().toUpperCase() + "%'");
/*    */     }
/* 58 */     if (momdto.getAae030() != null && !momdto.getAae030().equals("")) {
/* 59 */       sql.append(" and a.aae030 >= " + momdto.getAae030());
/*    */     }
/* 61 */     if (momdto.getAae031() != null && !momdto.getAae031().equals("")) {
/* 62 */       sql.append(" and a.aae030 <= " + momdto.getAae031());
/*    */     }
/*    */     
/* 65 */     HBSession sess = HBUtil.getHBSession();
/* 66 */     Query query = sess.createQuery(String.valueOf(sql.toString()) + " order by aka101 desc");
/* 67 */     List<Kb01> list = query.list();
/* 68 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(MedOrgMgmtDTO maindto) throws AppException {
/* 77 */     HBSession sess = HBUtil.getHBSession();
/* 78 */     Kb01 kb01 = new Kb01();
/* 79 */     kb01 = (Kb01)sess.load(Kb01.class, maindto.getAaz107());
/* 80 */     kb01.setAae008(maindto.getAae008());
/* 81 */     kb01.setAae009(maindto.getAae009());
/* 82 */     kb01.setAae010(maindto.getAae010());
/* 83 */     sess.update(kb01);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalmaintainmgmt\bs\MedOrgAccountsMgmtBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
