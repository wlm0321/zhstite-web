//ODA Generated JavaScript Stub for BenefitDetailsVS.java.findInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findInfoStub.js"></script>
function findInfo(aac001,aac007,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aac007 = aac007;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitdetails/FindInfoAction.do?method=findInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

