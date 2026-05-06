//ODA Generated JavaScript Stub for AppNewAddRegVerifyVS.java.getNewAddRegInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getNewAddRegInfoStub.js"></script>
function getNewAddRegInfo(aaz001,cae005,aac003,eac001,aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.cae005 = cae005;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/appnewaddregverify/GetNewAddRegInfoAction.do?method=getNewAddRegInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

