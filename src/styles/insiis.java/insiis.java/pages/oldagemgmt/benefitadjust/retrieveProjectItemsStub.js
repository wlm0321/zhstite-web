//ODA Generated JavaScript Stub for BenefitAdjustVS.java.retrieveProjectItems
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveProjectItemsStub.js"></script>
function retrieveProjectItems(aac001,eae003,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitadjust/RetrieveProjectItemsAction.do?method=retrieveProjectItems',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

