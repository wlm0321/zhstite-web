//ODA Generated JavaScript Stub for NetVerifyVS.java.getComAlterInfo2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getComAlterInfo2Stub.js"></script>
function getComAlterInfo2(aab001,cae005,aab301,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001 = aab001;
  ODA_TRANSMIT_OBJECT.cae005 = cae005;
  ODA_TRANSMIT_OBJECT.aab301 = aab301;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netdeclareverify/GetComAlterInfo2Action.do?method=getComAlterInfo2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

