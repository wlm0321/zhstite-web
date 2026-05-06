//ODA Generated JavaScript Stub for SWBatchAdjustVS.java.loadAllBenefitItem
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadAllBenefitItemStub.js"></script>
function loadAllBenefitItem(benefitItemDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.benefitItemDTO = benefitItemDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/swbatchadjust/LoadAllBenefitItemAction.do?method=loadAllBenefitItem',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

