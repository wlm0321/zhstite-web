//ODA Generated JavaScript Stub for LxpoRescueVS.java.getlxpoInfosh
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getlxpoInfoshStub.js"></script>
function getlxpoInfosh(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/lxporescue/GetlxpoInfoshAction.do?method=getlxpoInfosh',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

