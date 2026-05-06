//ODA Generated JavaScript Stub for NetPaymentWageVerifyVS.java.getOrganizationInfo2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getOrganizationInfo2Stub.js"></script>
function getOrganizationInfo2(aaz001,cae005,aab301,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.cae005 = cae005;
  ODA_TRANSMIT_OBJECT.aab301 = aab301;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netpaymentwageverify/GetOrganizationInfo2Action.do?method=getOrganizationInfo2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

