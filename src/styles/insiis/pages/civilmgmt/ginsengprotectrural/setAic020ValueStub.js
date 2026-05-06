//ODA Generated JavaScript Stub for GinsengProtectRuralVS.java.setAic020Value
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="setAic020ValueStub.js"></script>
function setAic020Value(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ginsengprotectrural/SetAic020ValueAction.do?method=setAic020Value',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

