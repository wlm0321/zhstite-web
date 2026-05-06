//ODA Generated JavaScript Stub for jbRuralOldageTransferVS.java.doCountm
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="doCountmStub.js"></script>
function doCountm(eac062,money_s,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac062 = eac062;
  ODA_TRANSMIT_OBJECT.money_s = money_s;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbruraloldagetransfer/DoCountmAction.do?method=doCountm',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

