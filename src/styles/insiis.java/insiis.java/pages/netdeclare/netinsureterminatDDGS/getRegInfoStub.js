//ODA Generated JavaScript Stub for NetInsureTerminatDDGSVS.java.getRegInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRegInfoStub.js"></script>
function getRegInfo(aaz001,aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netinsureterminatDDGS/GetRegInfoAction.do?method=getRegInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

