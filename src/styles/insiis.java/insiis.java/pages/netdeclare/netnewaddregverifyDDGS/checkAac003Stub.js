//ODA Generated JavaScript Stub for NetNewAddRegverifyDDGSVS.java.checkAac003
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAac003Stub.js"></script>
function checkAac003(aae135,aac003,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  ODA_TRANSMIT_OBJECT.aac003 = aac003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/netdeclare/netnewaddregverifyDDGS/CheckAac003Action.do?method=checkAac003',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

