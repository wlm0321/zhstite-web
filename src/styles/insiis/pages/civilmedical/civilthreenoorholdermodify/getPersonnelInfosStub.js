//ODA Generated JavaScript Stub for CivilThreeNoOrHolderModifyVS.java.getPersonnelInfos
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonnelInfosStub.js"></script>
function getPersonnelInfos(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/civilmedical/civilthreenoorholdermodify/GetPersonnelInfosAction.do?method=getPersonnelInfos',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

