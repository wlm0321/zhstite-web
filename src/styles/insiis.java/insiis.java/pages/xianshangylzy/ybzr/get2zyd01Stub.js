//ODA Generated JavaScript Stub for ylydzrShVS.java.get2zyd01
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="get2zyd01Stub.js"></script>
function get2zyd01(aga001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aga001 = aga001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/ybzr/Get2zyd01Action.do?method=get2zyd01',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

