//ODA Generated JavaScript Stub for jbRuralOldageTransferVS.java.Countyearm
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="CountyearmStub.js"></script>
function Countyearm(eac061,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac061 = eac061;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbruraloldagetransfer/CountyearmAction.do?method=Countyearm',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

