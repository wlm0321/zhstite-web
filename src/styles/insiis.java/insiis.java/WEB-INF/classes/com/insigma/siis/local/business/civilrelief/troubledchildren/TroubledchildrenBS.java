/*    */ package WEB.com.insigma.siis.local.business.civilrelief.troubledchildren;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.civilmgmt.entity.Hxk1;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.module.civilrelief.troubledchildren.HXK1DTO;
/*    */ import com.insigma.siis.local.module.civilrelief.troubledchildren.TroubledchildrenDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Date;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TroubledchildrenBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<HXK1DTO> takeHXK1() throws AppException {
/* 26 */     HBSession sess = HBUtil.getHBSession();
/* 27 */     Date now = new Date();
/* 28 */     SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
/*    */ 
/*    */     
/* 31 */     String date1 = dateFormat.format(now);
/* 32 */     int year = Integer.parseInt(date1.substring(0, 4)) - 18;
/* 33 */     String date = String.valueOf(year) + date1.substring(4, 6) + date1.substring(6, 8);
/* 34 */     List<HXK1DTO> dtoLst = new ArrayList<HXK1DTO>();
/* 35 */     String sql = "select a.aac001,a.aac003,a.aae135,b.hkc001,b.hxk002,b.hkc037,b.aae030,b.aae031,b.hkc036 from Ac01 a,Hxk1 b where a.aac001 = b.aac001 and a.aac006<" + date;
/*    */ 
/*    */     
/* 38 */     CommonQueryBS query = new CommonQueryBS();
/* 39 */     query.setConnection(sess.connection());
/* 40 */     query.setQuerySQL(sql);
/* 41 */     Vector<?> vector = query.query();
/* 42 */     Iterator<?> iterator = vector.iterator();
/*    */     
/* 44 */     while (iterator.hasNext()) {
/* 45 */       HashMap tmp = (HashMap)iterator.next();
/* 46 */       HXK1DTO dto = new HXK1DTO();
/* 47 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 48 */       dtoLst.add(dto);
/*    */     } 
/*    */     
/* 51 */     return dtoLst;
/*    */   }
/*    */   
/*    */   public HXK1DTO checkPerson(HXK1DTO dto) throws AppException {
/* 55 */     HBSession sess = HBUtil.getHBSession();
/* 56 */     String sql = "select a.aac001,a.aac003,a.aac004,a.aac006,a.aae135,b.hkc001,b.hxk002,b.aae030,b.aae031 from ac01 a,hxk1 b where a.aac001 = b.aac001 and a.aac001 = " + dto.getAac001();
/*    */ 
/*    */     
/* 59 */     HXK1DTO dto1 = new HXK1DTO();
/* 60 */     CommonQueryBS query = new CommonQueryBS();
/* 61 */     query.setConnection(sess.connection());
/* 62 */     query.setQuerySQL(sql);
/* 63 */     Vector<?> vector = query.query();
/* 64 */     Iterator<?> iterator = vector.iterator();
/*    */     
/* 66 */     while (iterator.hasNext()) {
/* 67 */       HashMap tmp = (HashMap)iterator.next();
/* 68 */       CopyIgnoreProperty.copyHashMap(tmp, dto1);
/*    */     } 
/* 70 */     return dto1;
/*    */   }
/*    */   
/*    */   public void save(TroubledchildrenDTO dto) throws Exception {
/* 74 */     HBSession sess = HBUtil.getHBSession();
/* 75 */     List<Hxk1> hxk1lst = sess.createQuery("from Hxk1 where aac001 = " + dto.getAac001()).list();
/* 76 */     if (hxk1lst.size() == 0) {
/* 77 */       throw new Exception("鏌ヨ涓嶅埌璇ヤ汉鍛樼浉鍏充俊鎭?);
/*    */     }
/* 79 */     if (hxk1lst.size() != 0) {
/* 80 */       Hxk1 hxk1 = hxk1lst.get(0);
/* 81 */       String aae031 = String.valueOf(dto.getAae031().substring(0, 4)) + dto.getAae031().substring(5, 7) + dto.getAae031().substring(8, 10);
/* 82 */       hxk1.setAae031(Long.valueOf(Long.parseLong(aae031)));
/* 83 */       sess.save(hxk1);
/* 84 */       sess.flush();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilrelief\troubledchildren\TroubledchildrenBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
