/*    */ package WEB.com.insigma.siis.local.module.landlessmgmt.landlesstTmpNote;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Bc15;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.Bc15tmp;
/*    */ import com.insigma.siis.local.module.landlessmgmt.landlesstTmpNote.Bc15tmpDTO;
/*    */ import com.insigma.siis.local.module.landlessmgmt.landlesstTmpNote.LandlesstTmpNoteDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.HashMap;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.Vector;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class LandlesstTmpNoteVS
/*    */   extends VSSupport
/*    */ {
/*    */   public LandlesstTmpNoteDTO query(LandlesstTmpNoteDTO dto) throws AppException {
/* 27 */     HBSession sess = HBUtil.getHBSession();
/* 28 */     LandlesstTmpNoteDTO outdto = new LandlesstTmpNoteDTO();
/* 29 */     String querySQL = "Select B.BAB107,B.BAB110,a.bac148,A.AAC049,F_GETAA10('AAB301',A.AAB301) AAB301,B.AAF013,B.AAF030,A.BAE332,nvl(a.bae333,0) bae333,a.bac150,a.aae013  from BC15 A,BB10 B Where A.BAZ216=B.BAZ216  And a.AAC147='" + 
/*    */       
/* 31 */       dto.getAac147() + "' and a.bae334='1'";
/* 32 */     sess.createSQLQuery(querySQL);
/* 33 */     CommonQueryBS query = new CommonQueryBS();
/* 34 */     query.setConnection(sess.connection());
/* 35 */     query.setQuerySQL(querySQL);
/* 36 */     Vector<?> vector = query.query();
/* 37 */     Iterator<?> iterator = vector.iterator();
/* 38 */     while (iterator.hasNext()) {
/* 39 */       HashMap tmp = (HashMap)iterator.next();
/* 40 */       CopyIgnoreProperty.copyHashMap(tmp, outdto);
/*    */     } 
/* 42 */     if (outdto.getBab107() == null) {
/* 43 */       throw new AppException("璇ヤ汉鍛樹笉鏄暣鏀逛汉鍛?);
/*    */     }
/*    */     
/* 46 */     String querysql = "Select bac150,aac147,aac003,aaa027,aab301,aae013,to_char(modify_time,'yyyymmdd hh24:mi:ss') modify_time from bc15_tmp where aac147='" + dto.getAac147() + "' order by modify_time desc";
/* 47 */     query.setQuerySQL(querysql);
/* 48 */     vector = query.query();
/* 49 */     List<Bc15tmpDTO> bc15outlist = new ArrayList<Bc15tmpDTO>();
/* 50 */     iterator = vector.iterator();
/* 51 */     while (iterator.hasNext()) {
/* 52 */       Bc15tmpDTO bc15outdto = new Bc15tmpDTO();
/* 53 */       HashMap tmp = (HashMap)iterator.next();
/* 54 */       CopyIgnoreProperty.copyHashMap(tmp, bc15outdto);
/* 55 */       bc15outlist.add(bc15outdto);
/*    */     } 
/* 57 */     outdto.setBc15tmpList(bc15outlist);
/* 58 */     return outdto;
/*    */   }
/*    */   public void save(LandlesstTmpNoteDTO dto) throws AppException {
/* 61 */     HBSession sess = HBUtil.getHBSession();
/* 62 */     List<Bc15tmp> bc15tmplist = sess.createQuery("from Bc15tmp where aac147='" + dto.getAac147() + "' order by xh desc").list();
/* 63 */     if (!bc15tmplist.isEmpty()) {
/* 64 */       String aae013_tab = "";
/* 65 */       if (dto.getAae013_save().equals("1")) {
/* 66 */         aae013_tab = "鏁存敼瀹屾垚";
/* 67 */       } else if (dto.getAae013_save().equals("0")) {
/* 68 */         aae013_tab = "閫€鍥?;
/*    */       } 
/* 70 */       if (aae013_tab.equals(((Bc15tmp)bc15tmplist.get(0)).getAae013())) {
/* 71 */         if (((Bc15tmp)bc15tmplist.get(0)).getAae013().equals("鏁存敼瀹屾垚")) {
/* 72 */           throw new AppException("宸叉暣鏀逛汉鍛樹笉鑳藉啀娆℃暣鏀?);
/*    */         }
/* 74 */         throw new AppException("宸查€€鍥炰汉鍛樹笉鑳藉啀娆￠€€鍥?);
/*    */       } 
/*    */     } 
/*    */     
/* 78 */     Bc15 bc15 = (Bc15)sess.createQuery("from Bc15 where aac147='" + dto.getAac147() + "'").uniqueResult();
/* 79 */     Bc15tmp bc15tmp = new Bc15tmp();
/* 80 */     bc15tmp.setXh(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_XH001"))));
/* 81 */     bc15tmp.setBaz218(bc15.getBaz218());
/* 82 */     bc15tmp.setBaz216(bc15.getBaz216());
/* 83 */     bc15tmp.setRac001(bc15.getRac001());
/* 84 */     bc15tmp.setAac147(bc15.getAac147());
/* 85 */     bc15tmp.setAac003(bc15.getAac003());
/* 86 */     bc15tmp.setAaa027(bc15.getAaa027());
/* 87 */     bc15tmp.setAab301(bc15.getAab301());
/* 88 */     bc15tmp.setBac150(bc15.getBac150());
/* 89 */     bc15tmp.setAae140("170");
/* 90 */     bc15tmp.setAac001(bc15.getAac001());
/* 91 */     bc15tmp.setModify_time(HBUtil.getSysdate());
/* 92 */     if (dto.getAae013_save().equals("1")) {
/* 93 */       bc15tmp.setAae013("鏁存敼瀹屾垚");
/* 94 */     } else if (dto.getAae013_save().equals("0")) {
/* 95 */       bc15tmp.setAae013("閫€鍥?);
/*    */     } 
/* 97 */     bc15tmp.setClbz("0");
/* 98 */     bc15tmp.setCwxx("");
/* 99 */     sess.save(bc15tmp);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\landlessmgmt\landlesstTmpNote\LandlesstTmpNoteVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
