//ODA Generated JavaScript Stub for YBAgeElementVS.java.geizhnx
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="geizhnxStub.js"></script>
function geizhnx(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ybageelement/GeizhnxAction.do?method=geizhnx',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

