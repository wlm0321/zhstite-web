//ODA Generated JavaScript Stub for ArchivesQueryVS.java.BenefitOtherOncePay
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="BenefitOtherOncePayStub.js"></script>
function BenefitOtherOncePay(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/archivesquery/BenefitOtherOncePayAction.do?method=BenefitOtherOncePay',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

