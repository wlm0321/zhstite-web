/*    */ package WEB.com.insigma.siis.local.business.retireesocializemanage.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.entity.If01;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.entity.If03;
/*    */ import com.insigma.siis.local.business.retireesocializemanage.entity.If04;
/*    */ import com.insigma.siis.local.module.retireesocializemanage.personexception.PersonExceptionDto;
/*    */ import com.insigma.siis.local.module.retireesocializemanage.personexception.personInfo;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class PersonExceptionBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(PersonExceptionDto dto) throws AppException {
/* 23 */     HBSession sess = HBUtil.getHBSession();
/* 24 */     SysCal syscal = new SysCal();
/* 25 */     for (int i = 0; i < dto.getLists().size(); i++) {
/* 26 */       personInfo info = new personInfo();
/* 27 */       info = dto.getLists().get(i);
/* 28 */       Query queryIf01 = sess.createQuery("from If01 where aac001=:aac001");
/* 29 */       queryIf01.setLong("aac001", info.getAac001().longValue());
/* 30 */       List<If01> if01List = queryIf01.list();
/* 31 */       if (if01List.size() > 0) {
/* 32 */         if (info.getIfa020() != null && !"".equals(info.getIfa020())) {
/* 33 */           If04 if04 = new If04();
/* 34 */           Long aaz308 = null;
/*    */           try {
/* 36 */             aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF04");
/* 37 */           } catch (Exception exception) {}
/*    */ 
/*    */           
/* 40 */           if04.setAaz308(aaz308);
/* 41 */           if04.setAac001(info.getAac001());
/* 42 */           if04.setAae002(syscal.getOpym());
/* 43 */           if04.setEae001("IF01");
/* 44 */           if04.setAae122("IFA009");
/* 45 */           if04.setAae123(((If01)if01List.get(0)).getIfa009());
/* 46 */           if04.setAae124("1");
/* 47 */           if04.setAae121("寮傚父鏍囧噯");
/* 48 */           if04.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 49 */           if04.setAae036(HBUtil.getSysdate());
/* 50 */           if04.setIfa014("璁よ瘉寮傚父浜哄憳");
/* 51 */           sess.save(if04);
/*    */           
/* 53 */           ((If01)if01List.get(0)).setIfa009("1");
/* 54 */           sess.update(if01List.get(0));
/*    */           
/*    */           try {
/* 57 */             aaz308 = BusinessLogBS.initializeBusEvent(dto.getAaz002(), "IF03");
/* 58 */           } catch (Exception exception) {}
/*    */ 
/*    */           
/* 61 */           If03 if03 = new If03();
/* 62 */           if03.setAac001(info.getAac001());
/* 63 */           if03.setAaz308(aaz308);
/* 64 */           if03.setAae002(syscal.getOpym());
/* 65 */           if03.setIfa020(info.getIfa020());
/* 66 */           if03.setIfa021(dto.getBeizhu());
/* 67 */           if03.setAae036(HBUtil.getSysdate());
/* 68 */           sess.save(if03);
/*    */         } 
/*    */       } else {
/*    */         
/* 72 */         throw new AppException("鑾峰彇闀囪閬撲俊鎭?);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\retireesocializemanage\bs\PersonExceptionBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
