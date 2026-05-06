/*    */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.entity.Aa10;
/*    */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransVillageInputDTO;
/*    */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class LandtransVillageInputBS
/*    */   extends BSSupport {
/*    */   public List<KeyAndValueDTO<String, String>> loadTownInfo() throws AppException {
/* 17 */     HBSession sess = HBUtil.getHBSession();
/* 18 */     Query query = sess.createQuery("from Aa10 a where a.aaa100=:aaa100 order by aaa102");
/* 19 */     query.setString("aaa100", "EAB009");
/* 20 */     List<Aa10> listAa10 = query.list();
/* 21 */     if (listAa10.size() <= 0) {
/* 22 */       throw new AppException("鏈壘鍒伴晣琛楅亾淇℃伅");
/*    */     }
/* 24 */     List<KeyAndValueDTO<String, String>> list = new ArrayList<KeyAndValueDTO<String, String>>();
/* 25 */     for (Aa10 i : listAa10) {
/* 26 */       KeyAndValueDTO<String, String> dto = new KeyAndValueDTO();
/* 27 */       dto.setKey(i.getAaa102());
/* 28 */       dto.setValue(i.getAaa103());
/* 29 */       list.add(dto);
/*    */     } 
/* 31 */     return list;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<LandtransVillageInputDTO> loadVillageInfo(String eab009) throws AppException {
/* 36 */     HBSession sess = HBUtil.getHBSession();
/* 37 */     Query query = sess.createQuery("from Aa10 a where a.aaa100=:aaa100 and aaa105=:aaa105 order by aaa102");
/* 38 */     query.setString("aaa100", "EAZ114");
/* 39 */     query.setString("aaa105", eab009);
/* 40 */     List<Aa10> listAa10 = query.list();
/* 41 */     if (listAa10.size() <= 0)
/*    */     {
/* 43 */       return null;
/*    */     }
/* 45 */     List<LandtransVillageInputDTO> list = new ArrayList<LandtransVillageInputDTO>();
/* 46 */     for (Aa10 i : listAa10) {
/* 47 */       LandtransVillageInputDTO dto = new LandtransVillageInputDTO();
/* 48 */       dto.setAaa100(i.getAaa100());
/* 49 */       dto.setAaa102(i.getAaa102());
/* 50 */       dto.setAaa103(i.getAaa103());
/* 51 */       dto.setAaa104(i.getAaa104());
/* 52 */       dto.setAaa105(i.getAaa105());
/* 53 */       dto.setAae100(i.getAae100());
/* 54 */       dto.setAaz093(i.getAaz093());
/*    */ 
/*    */       
/* 57 */       list.add(dto);
/*    */     } 
/* 59 */     return list;
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(LandtransVillageInputDTO VillDTO) throws AppException {
/* 64 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 66 */     Query query = sess.createQuery("Select a.aaa102 From Aa10 a Where a.aaz093 In (Select Max(b.aaz093) From Aa10 b Where b.aaa100=:aaa100)");
/* 67 */     query.setString("aaa100", "EAZ114");
/*    */     
/* 69 */     List<String> list = query.list();
/* 70 */     Long aaa102 = Long.valueOf(0L);
/* 71 */     if (list.size() <= 0 || list.get(0) == null) {
/*    */       
/* 73 */       aaa102 = Long.valueOf(1L);
/*    */     } else {
/*    */       
/* 76 */       aaa102 = Long.valueOf(Long.valueOf(list.get(0)).longValue() + 1L);
/*    */     } 
/* 78 */     Aa10 aa10 = new Aa10();
/* 79 */     aa10.setAaa100("EAZ114");
/* 80 */     aa10.setAaa102(aaa102.toString());
/* 81 */     aa10.setAaa103(VillDTO.getAaa103());
/* 82 */     aa10.setAaa104("1");
/* 83 */     aa10.setAaa105(VillDTO.getAaa105());
/* 84 */     aa10.setAae100("1");
/* 85 */     Long aaz093 = Long.valueOf(HBUtil.getSequence("SQ_AAZ093"));
/* 86 */     aa10.setAaz093(aaz093);
/* 87 */     sess.save(aa10);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\LandtransVillageInputBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
