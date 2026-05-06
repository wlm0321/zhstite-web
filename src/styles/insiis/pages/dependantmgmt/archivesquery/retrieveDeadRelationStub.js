//ODA Generated JavaScript Stub for ArchivesQueryVS.java.retrieveDeadRelation
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveDeadRelationStub.js"></script>
function retrieveDeadRelation(aac001,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/archivesquery/RetrieveDeadRelationAction.do?method=retrieveDeadRelation',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

