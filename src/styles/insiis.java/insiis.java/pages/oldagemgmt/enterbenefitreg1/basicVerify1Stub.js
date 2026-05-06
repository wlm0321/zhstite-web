//ODA Generated JavaScript Stub for Enterbenefitreg1VS.java.basicVerify1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="basicVerify1Stub.js"></script>
function basicVerify1(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterbenefitreg1/BasicVerify1Action.do?method=basicVerify1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

