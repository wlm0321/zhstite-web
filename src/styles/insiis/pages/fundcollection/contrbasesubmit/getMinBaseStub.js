//ODA Generated JavaScript Stub for ContrBaseSubmitVS.java.getMinBase
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getMinBaseStub.js"></script>
function getMinBase(year,grid,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.year = year;
  ODA_TRANSMIT_OBJECT.grid = grid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/contrbasesubmit/GetMinBaseAction.do?method=getMinBase',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

