//ODA Generated JavaScript Stub for GinsengProtectRuralVS.java.getSum
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getSumStub.js"></script>
function getSum(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/ginsengprotectrural/GetSumAction.do?method=getSum',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

