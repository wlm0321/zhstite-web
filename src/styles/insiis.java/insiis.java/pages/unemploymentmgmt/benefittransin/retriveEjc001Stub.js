//ODA Generated JavaScript Stub for BenefitTransInVS.java.retriveEjc001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveEjc001Stub.js"></script>
function retriveEjc001(ejc004,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ejc004 = ejc004;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/benefittransin/RetriveEjc001Action.do?method=retriveEjc001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

