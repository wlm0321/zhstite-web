/*    */ package WEB.com.insigma.siis.local.business.civiladmin.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.CivilAdminBS;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.CivilAdminDTO;
/*    */ import com.insigma.siis.local.business.civiladmin.entity.Kc61;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CivilAlterBS
/*    */ {
/*    */   public List<CivilAdminDTO> getPersonCivilInfoForChange(Long aac001) throws AppException {
/* 27 */     HBSession session = HBUtil.getHBSession();
/* 28 */     List<CivilAdminDTO> list = new ArrayList<CivilAdminDTO>();
/* 29 */     CommonQueryBS query = new CommonQueryBS();
/* 30 */     query.setConnection(session.connection());
/* 31 */     String sql = "select a.aac003,a.aae135,b.ekz004,b.aac001,b.akc021,b.aae030,b.aae100,b.eae020 from  ac01 a,kc61 b where a.aac001=b.aac001 and b.aae100='1'";
/*    */     
/* 33 */     if (aac001 != null && !aac001.toString().equalsIgnoreCase("")) {
/* 34 */       sql = String.valueOf(sql) + " and b.aac001=" + aac001;
/*    */     }
/* 36 */     query.setQuerySQL(sql);
/* 37 */     Vector<?> vector = query.query();
/* 38 */     Iterator<?> iterator = vector.iterator();
/* 39 */     if (iterator.hasNext()) {
/* 40 */       while (iterator.hasNext()) {
/* 41 */         CivilAdminDTO dto = new CivilAdminDTO();
/* 42 */         HashMap tmp = (HashMap)iterator.next();
/* 43 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 44 */         list.add(dto);
/*    */       } 
/*    */     }
/* 47 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(List<CivilAdminDTO> dtolist) throws AppException {
/* 57 */     HBSession session = HBUtil.getHBSession();
/* 58 */     for (int i = 0; i < dtolist.size(); i++) {
/* 59 */       CivilAdminDTO dto = new CivilAdminDTO();
/* 60 */       dto = dtolist.get(i);
/* 61 */       if (dto.getAae100().equalsIgnoreCase("2")) {
/* 62 */         Kc61 kc61one = new Kc61();
/* 63 */         kc61one = getInfoFromKc61(((CivilAdminDTO)dtolist.get(i)).getEkz004());
/* 64 */         kc61one.setAae031(DateUtil.sysDateToNum());
/* 65 */         kc61one.setAae036(HBUtil.getSysdate());
/* 66 */         kc61one.setAae100("3");
/* 67 */         session.update(kc61one);
/*    */       } else {
/* 69 */         Kc61 kc61two = new Kc61();
/* 70 */         kc61two = getInfoFromKc61(((CivilAdminDTO)dtolist.get(i)).getEkz004());
/* 71 */         kc61two.setAae100("2");
/* 72 */         session.update(kc61two);
/* 73 */         (new CivilAdminBS()).saveKc61(dtolist.get(i));
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Kc61 getInfoFromKc61(Long ekz004) throws AppException {
/* 86 */     HBSession session = HBUtil.getHBSession();
/* 87 */     Kc61 kc61 = new Kc61();
/* 88 */     Query kc61Query = session.createQuery("from Kc61 a where a.ekz004=:ekz004 and a.aae100='1'");
/* 89 */     kc61Query.setLong("ekz004", ekz004.longValue());
/* 90 */     List<Kc61> kc61list = kc61Query.list();
/* 91 */     if (kc61list.size() > 0) {
/* 92 */       kc61 = kc61list.get(0);
/*    */     }
/* 94 */     return kc61;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civiladmin\bs\CivilAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
