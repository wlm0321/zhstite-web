//ODA Generated JavaScript Stub for PayForHrAndRslbVS.java.queryItem
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryItemStub.js"></script>
function queryItem(pfesdto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.pfesdto = pfesdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/payforhrandrslb/QueryItemAction.do?method=queryItem',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

