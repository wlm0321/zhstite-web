//ODA Generated JavaScript Stub for MedtijianVS.java.queryByRetire
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="queryByRetireStub.js"></script>
function queryByRetire(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medtijian/QueryByRetireAction.do?method=queryByRetire',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

