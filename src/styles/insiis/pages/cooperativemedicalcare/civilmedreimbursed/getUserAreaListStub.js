//ODA Generated JavaScript Stub for CivilMedReimbursedVS.java.getUserAreaList
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getUserAreaListStub.js"></script>
function getUserAreaList(userid,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.userid = userid;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/civilmedreimbursed/GetUserAreaListAction.do?method=getUserAreaList',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

