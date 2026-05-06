//ODA Generated JavaScript Stub for GinsengProtectRuralVS.java.checkAac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkAac001Stub.js"></script>
function checkAac001(aac001,aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ginsengprotectrural/CheckAac001Action.do?method=checkAac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

