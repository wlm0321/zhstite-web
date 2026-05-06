//ODA Generated JavaScript Stub for GinsengProtectRuralVS.java.checkJBInsure
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkJBInsureStub.js"></script>
function checkJBInsure(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ginsengprotectrural/CheckJBInsureAction.do?method=checkJBInsure',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

