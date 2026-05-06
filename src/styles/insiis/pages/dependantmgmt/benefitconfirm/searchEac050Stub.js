//ODA Generated JavaScript Stub for BenefitConfirmVS.java.searchEac050
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchEac050Stub.js"></script>
function searchEac050(eac049,aae144,aic333,aaz253,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac049 = eac049;
  ODA_TRANSMIT_OBJECT.aae144 = aae144;
  ODA_TRANSMIT_OBJECT.aic333 = aic333;
  ODA_TRANSMIT_OBJECT.aaz253 = aaz253;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/benefitconfirm/SearchEac050Action.do?method=searchEac050',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

