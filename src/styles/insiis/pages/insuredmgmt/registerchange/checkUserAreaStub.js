//ODA Generated JavaScript Stub for RegisterChangeVS.java.checkUserArea
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkUserAreaStub.js"></script>
function checkUserArea(area,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.area = area;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/registerchange/CheckUserAreaAction.do?method=checkUserArea',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

