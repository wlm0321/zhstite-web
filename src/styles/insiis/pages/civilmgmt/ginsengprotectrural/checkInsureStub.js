//ODA Generated JavaScript Stub for GinsengProtectRuralVS.java.checkInsure
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkInsureStub.js"></script>
function checkInsure(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ginsengprotectrural/CheckInsureAction.do?method=checkInsure',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

