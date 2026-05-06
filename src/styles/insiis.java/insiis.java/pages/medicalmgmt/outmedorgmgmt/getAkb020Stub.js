//ODA Generated JavaScript Stub for OutMedOrgMgmtVS.java.getAkb020
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAkb020Stub.js"></script>
function getAkb020(aaa027,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaa027 = aaa027;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/outmedorgmgmt/GetAkb020Action.do?method=getAkb020',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

