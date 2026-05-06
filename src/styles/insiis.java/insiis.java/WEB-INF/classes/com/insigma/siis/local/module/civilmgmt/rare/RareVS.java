/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.rare;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.entity.Hkm2;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.module.civilmgmt.rare.RareDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ public class RareVS
/*    */   extends VSSupport {
/*    */   private Long aaz002;
/*    */   
/*    */   public List<RareDTO> takeHKM2(String aac001) throws AppException {
/* 26 */     List<RareDTO> list = new ArrayList<RareDTO>();
/*    */     
/* 28 */     HBSession sess = HBUtil.getHBSession();
/* 29 */     String str = "";
/* 30 */     if (aac001 != null && !aac001.equals("-1")) {
/* 31 */       str = " and a.aac001='" + aac001 + "'";
/*    */     }
/* 33 */     CommonQueryBS query_person = new CommonQueryBS();
/* 34 */     query_person.setConnection(sess.connection());
/*    */ 
/*    */     
/* 37 */     String sql = "select a.hkm001,a.hkc002,a.aac001,a.aka121, a.aaz107,a.hkm002,a.hkm003,a.aab301, a.aae011,a.aae036,b.aac003, b.aae135 from hkm2 a,ac01 b where a.aac001 = b.aac001 and a.aae100 = '1' and a.aae016 = '0'" + 
/*    */       
/* 39 */       str;
/* 40 */     query_person.setQuerySQL(sql);
/*    */     
/* 42 */     Vector<?> vector_person = query_person.query();
/* 43 */     Iterator<?> iterator_person = vector_person.iterator();
/* 44 */     while (iterator_person.hasNext()) {
/* 45 */       HashMap tmp = (HashMap)iterator_person.next();
/* 46 */       RareDTO dto = new RareDTO();
/* 47 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 48 */       list.add(dto);
/*    */     } 
/* 50 */     return list;
/*    */   }
/*    */   
/*    */   public void save(RareDTO dto) throws AppException {
/* 54 */     this.aaz002 = BusinessLogBS.initializeBusLog("H60001", "1");
/* 55 */     Long aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "HKM2");
/* 56 */     HBSession sess = HBUtil.getHBSession();
/* 57 */     Hkm2 hkm2 = new Hkm2();
/* 58 */     BeanUtil.propertyCopy(dto, hkm2);
/* 59 */     hkm2.setHkc002(Long.valueOf(Long.parseLong(HBUtil.getSequence("sq_hkc002"))));
/* 60 */     if (dto.getAka120().equals("E75.201")) {
/* 61 */       hkm2.setAka121("鎴堣阿鐥?);
/* 62 */     } else if (dto.getAka120().equals("G12.201")) {
/* 63 */       hkm2.setAka121("娓愬喕鐥?);
/* 64 */     } else if (dto.getAka120().equals("E70.000")) {
/* 65 */       hkm2.setAka121("鑻笝閰翱鐥?);
/*    */     } 
/* 67 */     hkm2.setAae036(HBUtil.getSysdate());
/* 68 */     hkm2.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 69 */     hkm2.setAae100("1");
/* 70 */     hkm2.setAae016("0");
/* 71 */     hkm2.setAaz002(this.aaz002);
/* 72 */     sess.save(hkm2);
/* 73 */     AuditManager.addAudit(this.aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 84 */     HBSession sess = HBUtil.getHBSession();
/* 85 */     Hkm2 hkm2 = sess.createQuery("from Hkm2 where aaz002 = " + aaz002 + " and aae100 = '1' and aae016 = '0' ").list().get(0);
/* 86 */     if (hkm2 != null) {
/* 87 */       hkm2.setAae016("1");
/* 88 */       hkm2.setAae015(HBUtil.getSysdate());
/* 89 */       hkm2.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 90 */       sess.save(hkm2);
/* 91 */       sess.flush();
/*    */     } else {
/*    */       
/* 94 */       throw new AppException("璇ヤ汉鍛樹笉瀛樺湪浠ユ湁鏁堢殑鏈鏍镐俊鎭紒锛?);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\rare\RareVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
