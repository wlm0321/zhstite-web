//ODA Generated JavaScript Stub for InsureRegVS.java.findPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findPersonInfoStub.js"></script>
function findPersonInfo(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insurereg/FindPersonInfoAction.do?method=findPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

