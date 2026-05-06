//ODA Generated JavaScript Stub for InsAccountParaMaintainVS.java.getInsAccInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsAccInfoStub.js"></script>
function getInsAccInfo(succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/insaccountparamaintain/GetInsAccInfoAction.do?method=getInsAccInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

