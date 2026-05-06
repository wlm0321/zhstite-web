//ODA Generated JavaScript Stub for InsureRelationsVS.java.getInsureRelations
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInsureRelationsStub.js"></script>
function getInsureRelations(eac066,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac066 = eac066;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/insuredefinitionrules/GetInsureRelationsAction.do?method=getInsureRelations',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

