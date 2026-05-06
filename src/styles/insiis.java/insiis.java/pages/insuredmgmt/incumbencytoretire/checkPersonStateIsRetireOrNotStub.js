//ODA Generated JavaScript Stub for IncumbencyToRetireVS.java.checkPersonStateIsRetireOrNot
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonStateIsRetireOrNotStub.js"></script>
function checkPersonStateIsRetireOrNot(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/incumbencytoretire/CheckPersonStateIsRetireOrNotAction.do?method=checkPersonStateIsRetireOrNot',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

