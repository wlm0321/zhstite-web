//ODA Generated JavaScript Stub for MedOrgMgmtVS.java.getAaz107
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAaz107Stub.js"></script>
function getAaz107(aaa027,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa027 = aaa027;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medorgmgmt/GetAaz107Action.do?method=getAaz107',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

