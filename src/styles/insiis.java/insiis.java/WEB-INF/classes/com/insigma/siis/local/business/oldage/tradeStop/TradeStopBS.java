/*    */ package WEB.com.insigma.siis.local.business.oldage.tradeStop;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*    */ import com.insigma.siis.local.business.benefitpay.entity.Acd7;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.module.oldagemgmt.tradeStop.TradeStopFrom;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.Date;
/*    */ import java.util.List;
/*    */ 
/*    */ public class TradeStopBS
/*    */ {
/*    */   public void save(TradeStopFrom from) throws AppException {
/* 22 */     HBSession sess = HBUtil.getHBSession();
/* 23 */     SysCal syscal = new SysCal();
/* 24 */     Long aaz308 = BusinessLogBS.initializeBusEvent(from.getAaz002(), "AC05");
/* 25 */     List<Ac60> li_ac60 = sess.createQuery(" from Ac60 a where a.id.eae003='11' and a.id.aac001=" + from.getAac001()).list();
/* 26 */     if (li_ac60.size() > 0) {
/* 27 */       for (int j = 0; j < li_ac60.size(); j++) {
/* 28 */         ((Ac60)li_ac60.get(j)).setAae116("2");
/* 29 */         ((Ac60)li_ac60.get(j)).setAae008(from.getAae042());
/* 30 */         sess.update(li_ac60.get(j));
/* 31 */         Acd7 acd7 = new Acd7();
/* 32 */         acd7.setAaz308(aaz308);
/* 33 */         acd7.setAaz002(from.getAaz002());
/* 34 */         acd7.setAae002(syscal.getOpym());
/* 35 */         acd7.setAac001(from.getAac001());
/* 36 */         acd7.setAaz159(((Ac60)li_ac60.get(j)).getAaz159());
/* 37 */         acd7.setAaz001(((Ac60)li_ac60.get(j)).getAaz001());
/* 38 */         acd7.setAaz308(aaz308);
/* 39 */         acd7.setAae013("浜嬩笟寰呴亣鍏朵粬鍘熷洜缁堟");
/* 40 */         acd7.setEac059("1003");
/* 41 */         acd7.setEac060("200301");
/* 42 */         acd7.setEac061(DateFactory.DateTranLong6(new Date()));
/* 43 */         acd7.setEae003("11");
/* 44 */         sess.save(acd7);
/*    */       } 
/*    */     } else {
/* 47 */       throw new AppException("璇ヤ汉鍛樻病鏈夊緟閬囨垨鑰呭緟閬囧紓甯?);
/*    */     } 
/* 49 */     List<Ac20> li_ac20 = sess.createQuery("from Ac20 where aae140='11' and aac001=" + from.getAac001()).list();
/* 50 */     if (li_ac20.size() > 0) {
/* 51 */       for (int j = 0; j < li_ac20.size(); j++) {
/* 52 */         ((Ac20)li_ac20.get(j)).setAac031("3");
/* 53 */         ((Ac20)li_ac20.get(j)).setAae036(new Date());
/* 54 */         sess.update(li_ac20.get(j));
/* 55 */         Ac05 ac05 = new Ac05();
/* 56 */         ac05.setAaz308(aaz308);
/* 57 */         ac05.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 58 */         ac05.setAae036(new Date());
/* 59 */         ac05.setAac050("07");
/* 60 */         ac05.setAae035(DateFactory.DateTranLong8(new Date()));
/* 61 */         ac05.setAae160("鍏朵粬鍘熷洜缁堟");
/* 62 */         ac05.setAaz157(((Ac20)li_ac20.get(j)).getAaz157());
/* 63 */         ac05.setAaz159(((Ac20)li_ac20.get(j)).getAaz159());
/* 64 */         sess.save(ac05);
/*    */       } 
/*    */     } else {
/* 67 */       throw new AppException("璇ヤ汉鍛樻病鏈夊緟閬囨垨鑰呭緟閬囧紓甯?);
/*    */     } 
/* 69 */     List<Ac02> li_ac02 = sess.createQuery("from Ac02 where aae140='11' and aac001=" + from.getAac001()).list();
/* 70 */     for (int i = 0; i < li_ac02.size(); i++) {
/* 71 */       ((Ac02)li_ac02.get(i)).setAac008("4");
/* 72 */       ((Ac02)li_ac02.get(i)).setAae036(new Date());
/* 73 */       sess.update(li_ac02.get(i));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\tradeStop\TradeStopBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
