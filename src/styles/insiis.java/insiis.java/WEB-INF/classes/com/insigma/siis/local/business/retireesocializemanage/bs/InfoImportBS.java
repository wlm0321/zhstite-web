/*    */ package WEB.com.insigma.siis.local.business.retireesocializemanage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.module.retireesocializemanage.infoimport.InfoImportDto;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InfoImportBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<InfoImportDto> contrastInfo(List<InfoImportDto> lists) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/* 21 */     List<InfoImportDto> lists2 = new ArrayList<InfoImportDto>();
/* 22 */     for (int i = 0; i < lists.size(); i++) {
/* 23 */       InfoImportDto dto = lists.get(i);
/*    */       
/* 25 */       IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 26 */       String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 27 */       if (aae135.equalsIgnoreCase("Error")) {
/* 28 */         dto.setCw("韬唤璇佹牸寮忎笉瀵癸紒");
/* 29 */         dto.setTemp("1");
/* 30 */         lists2.add(dto);
/*    */       }
/*    */       else {
/*    */         
/* 34 */         Query queryAc01 = sess.createQuery("from Ac01 where aae135=:aae135");
/* 35 */         queryAc01.setString("aae135", dto.getAae135());
/* 36 */         List<Ac01> ac01List = queryAc01.list();
/* 37 */         if (ac01List.size() <= 0) {
/*    */ 
/*    */           
/* 40 */           dto.setCw("璇ヨ韩浠借瘉娌℃湁瀵瑰簲鐨勪汉鍛?");
/* 41 */           dto.setTemp("1");
/* 42 */           lists2.add(dto);
/*    */         }
/*    */         else {
/*    */           
/* 46 */           Query queryAc01_2 = sess.createQuery("from Ac01 where aae135=:aae135 and aac003=:aac003");
/* 47 */           queryAc01_2.setString("aae135", dto.getAae135());
/* 48 */           queryAc01_2.setString("aac003", dto.getAac003());
/* 49 */           List<Ac01> ac01List_2 = queryAc01_2.list();
/* 50 */           if (ac01List_2.size() <= 0) {
/*    */ 
/*    */             
/* 53 */             dto.setCw("璇ヨ韩浠借瘉鍜屽鍚嶆病鏈夊搴旂殑浜哄憳!");
/* 54 */             dto.setTemp("1");
/* 55 */             lists2.add(dto);
/*    */           }
/*    */           else {
/*    */             
/* 59 */             Query queryAc01_3 = sess.createQuery("from Ac01 where aae135=:aae135 and aac003=:aac003 and eac001=:eac001");
/* 60 */             queryAc01_3.setString("aae135", dto.getAae135());
/* 61 */             queryAc01_3.setString("aac003", dto.getAac003());
/* 62 */             queryAc01_3.setString("eac001", dto.getEac001());
/* 63 */             List<Ac01> ac01List_3 = queryAc01_3.list();
/* 64 */             if (ac01List_3.size() <= 0)
/*    */             
/*    */             { 
/* 67 */               dto.setCw("璇ヨ韩浠借瘉,濮撳悕鍜岀ぞ淇濈紪鐮佹病鏈夊搴旂殑浜哄憳!");
/* 68 */               dto.setTemp("1");
/* 69 */               lists2.add(dto); }
/*    */             
/*    */             else
/*    */             
/* 73 */             { dto.setTemp("0");
/* 74 */               lists2.add(dto); } 
/*    */           } 
/*    */         } 
/*    */       } 
/* 78 */     }  return lists2;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\retireesocializemanage\bs\InfoImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
