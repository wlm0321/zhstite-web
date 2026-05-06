//ODA Generated JavaScript Stub for HospitalizeVerifyVS.java.queryItem
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryItemStub.js"></script>
function queryItem(mdldto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.mdldto = mdldto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/hospitalizeverify/QueryItemAction.do?method=queryItem',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

