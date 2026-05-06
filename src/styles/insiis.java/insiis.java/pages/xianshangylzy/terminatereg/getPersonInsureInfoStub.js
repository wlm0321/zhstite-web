//ODA Generated JavaScript Stub for TerminateRegVS.java.getPersonInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonInsureInfoStub.js"></script>
function getPersonInsureInfo(aac001,param,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.param = param;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/terminatereg/GetPersonInsureInfoAction.do?method=getPersonInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

