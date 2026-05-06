//ODA Generated JavaScript Stub for GinsengProtectRuralVS.java.checkac23
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkac23Stub.js"></script>
function checkac23(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ginsengprotectrural/Checkac23Action.do?method=checkac23',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

