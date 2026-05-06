//ODA Generated JavaScript Stub for InfoImportVS.java.contrastInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="contrastInfoStub.js"></script>
function contrastInfo(grid1Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.grid1Data = grid1Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/retireesocializemanage/infoimport/ContrastInfoAction.do?method=contrastInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

