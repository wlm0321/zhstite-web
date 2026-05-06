//ODA Generated JavaScript Stub for BenefitAdjustVS.java.retrieveItemInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveItemInfoStub.js"></script>
function retrieveItemInfo(aac001,grid,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.grid = grid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitadjust/RetrieveItemInfoAction.do?method=retrieveItemInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

