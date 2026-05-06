//ODA Generated JavaScript Stub for BenefitOncePayTownVS.java.getInsureEventInfoFromAc05
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsureEventInfoFromAc05Stub.js"></script>
function getInsureEventInfoFromAc05(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitoncepaytown/GetInsureEventInfoFromAc05Action.do?method=getInsureEventInfoFromAc05',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

