//ODA Generated JavaScript Stub for enterprisesteacheradjustwagesVS.java.loadAllBenefitItem
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadAllBenefitItemStub.js"></script>
function loadAllBenefitItem(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterprisesteacheradjustwages/LoadAllBenefitItemAction.do?method=loadAllBenefitItem',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

